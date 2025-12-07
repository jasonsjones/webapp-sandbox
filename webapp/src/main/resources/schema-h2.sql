DROP TABLE IF EXISTS authentication_info;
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

CREATE TABLE authentication_info (
    "id" UUID DEFAULT RANDOM_UUID() PRIMARY KEY,
    "user_id" UUID NOT NULL,
    "password_hash" VARCHAR(255) NOT NULL,
    "created_at" TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    "updated_at" TIMESTAMP WITH TIME ZONE,
    CONSTRAINT "fk_authentication_user" FOREIGN KEY ("user_id") REFERENCES user_ ("id") ON DELETE CASCADE
);