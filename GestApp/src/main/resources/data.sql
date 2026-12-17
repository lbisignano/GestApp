-- dipendenti
INSERT INTO dipendenti (id, nome, cognome, email, ruolo, reparto) VALUES
                                                                      ('f47ac10b-58cc-4372-a567-0e02b2c3d479', 'Mario', 'Rossi', 'mario.rossi@azienda.it', 'backend dev', 'sviluppo'),
                                                                      ('9b1deb4d-3b7d-4bad-9bdd-2b0d7b3dcb6d', 'Laura', 'Bianchi', 'laura.bianchi@azienda.it', 'project manager', 'consulenza'),
                                                                      ('1b9d6bcd-bbfd-4b2d-9b5d-ab8dfbbd4bed', 'Luca', 'Verdi', 'luca.verdi@azienda.it', 'front dev', 'sviluppo');

-- progetti
INSERT INTO progetti (id, nome, descrizione, data_inizio, data_fine, stato) VALUES
                                                                                ('6ba7b810-9dad-11d1-80b4-00c04fd430c8', 'GestApp', 'Applicazione gestionale', '2026-01-10', '2026-06-30', 'IN_CORSO'),
                                                                                ('38400000-8cf0-11bd-b23e-10b96e4ef00d', 'PhantomRecon', 'Multi tool di ricognizione', '2026-02-01', '2026-08-31', 'IN_ATTESA');

-- assegnazioni
INSERT INTO assegnazioni (id, dipendente_id, progetto_id, ore_allocate, ruolo_nel_progetto) VALUES
                                                                                                ('c9bf9e57-1685-4c89-bafb-ff5af830be8a', 'f47ac10b-58cc-4372-a567-0e02b2c3d479', '6ba7b810-9dad-11d1-80b4-00c04fd430c8', 10, 'svilippatore'),
                                                                                                ('e4eaaaf2-d142-11e1-b3e4-080027620cdd', '9b1deb4d-3b7d-4bad-9bdd-2b0d7b3dcb6d', '38400000-8cf0-11bd-b23e-10b96e4ef00d', 5, 'collaudo'),
                                                                                                ('7c9e6679-7425-40de-944b-e07fc1f90ae7', '1b9d6bcd-bbfd-4b2d-9b5d-ab8dfbbd4bed', '6ba7b810-9dad-11d1-80b4-00c04fd430c8', 8, 'tester');