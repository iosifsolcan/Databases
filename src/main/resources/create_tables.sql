CREATE TABLE accommodation
(
    id          INT PRIMARY KEY,
    type        VARCHAR(32),
    bedType    VARCHAR(32),
    maxGuests  INT,
    description VARCHAR(512)
);

CREATE TABLE room_fair
(
    id     INT PRIMARY KEY,
    value  DOUBLE PRECISION,
    season VARCHAR(32)
);

CREATE TABLE accommodation_room_fair_relation
(
    id               INT PRIMARY KEY,
    accommodation_id INT REFERENCES accommodation (id),
    room_fair_id     INT REFERENCES room_fair (id)
);