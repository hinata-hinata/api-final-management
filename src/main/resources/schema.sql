create table if not exists users (
                       id int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                       username varchar(50) not null unique,
                       password_hash text not null
);

create table if not exists questions (
                           id int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                           question_text text not null,
                           choice_1 text not null,
                           choice_2 text not null,
                           choice_3 text not null,
                           choice_4 text not null,
                           correct_choice int not null check (correct_choice between 1 and 4),
                           explanation text not null,
                           genre text not null
);

create unique index if not exists uq_questions_question_text
    on questions (question_text);

CREATE TABLE if not exists quiz_results (
                              id int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                              user_id int not null references users(id),
                              score int not null,
                              total_questions int not null,
                              played_at timestamp not null default current_timestamp,
                              check (score between 0 and total_questions)
);