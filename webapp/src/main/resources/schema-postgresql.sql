DROP TABLE IF EXISTS authentication_info;
DROP TABLE IF EXISTS user_;

CREATE TABLE user_ (
    "id" UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    "first_name" VARCHAR(255), 
    "last_name" VARCHAR(255), 
    "email" VARCHAR(255),
    "created_at" TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    "updated_at" TIMESTAMPTZ,
    CONSTRAINT "email_unique" UNIQUE ("email")
);

CREATE TABLE authentication_info (
    "id" UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    "user_id" UUID NOT NULL,
    "password_hash" VARCHAR(255) NOT NULL,
    "created_at" TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    "updated_at" TIMESTAMPTZ,
    CONSTRAINT "fk_authentication_user" FOREIGN KEY ("user_id") REFERENCES user_ ("id") ON DELETE CASCADE
);