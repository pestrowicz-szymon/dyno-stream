CREATE TABLE vehicle (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    make text CHECK (make <> ''),
    model text CHECK (model <> ''),
    production_year integer CHECK(production_year > 1800),
    info text CHECK (info <> ''),
    mass_kg integer NOT NULL CHECK (mass_kg > 0),
    declared_power_hp integer CHECK (declared_power_hp > 0),
    declared_torque_nm integer CHECK (declared_torque_nm > 0)
);
