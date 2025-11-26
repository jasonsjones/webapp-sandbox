DROP TABLE IF EXISTS user_;

CREATE TABLE user_ (
    "id" UUID DEFAULT RANDOM_UUID() PRIMARY KEY,
    "first_name" VARCHAR(255),
    "last_name" VARCHAR(255),
    "email" VARCHAR(255),
    "created_at" TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    "updated_at" TIMESTAMP WITH TIME ZONE,
    CONSTRAINT "email_unique" UNIQUE ("email")
);