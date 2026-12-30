-- Converts an existing `biblio` database from the old French schema to the
-- English one, keeping all rows. Run it once, after taking a backup.
-- New installations do not need it: import biblio.sql instead.

SET NAMES utf8mb4;

RENAME TABLE
  `adherent` TO `members`,
  `livre` TO `books`,
  `reservation` TO `reservations`,
  `transaction_livre` TO `loans`;

ALTER TABLE `members`
  CHANGE `nom` `last_name` varchar(100) NOT NULL,
  CHANGE `prenom` `first_name` varchar(100) NOT NULL,
  CHANGE `cin_nif` `national_id` varchar(30) NOT NULL,
  CHANGE `sexe` `gender` varchar(20) NOT NULL,
  CHANGE `date_naissance` `birth_date` varchar(20) NOT NULL,
  CHANGE `adresse` `address` varchar(200) NOT NULL,
  CHANGE `telephone` `phone` varchar(100) NOT NULL,
  CHANGE `statut` `status` varchar(20) NOT NULL;

ALTER TABLE `books`
  CHANGE `titre` `title` varchar(30) NOT NULL,
  CHANGE `auteur` `author` varchar(200) NOT NULL,
  CHANGE `date_parution` `publication_date` varchar(30) NOT NULL,
  CHANGE `resume` `summary` text NOT NULL,
  CHANGE `categorie` `category` varchar(20) NOT NULL,
  CHANGE `quantite` `quantity` int(11) NOT NULL,
  CHANGE `etat` `book_condition` varchar(10) NOT NULL;

ALTER TABLE `reservations`
  CHANGE `id_livre` `book_id` int(11) NOT NULL,
  CHANGE `id_adherent` `member_id` int(11) NOT NULL,
  CHANGE `statut` `status` tinyint(1) NOT NULL DEFAULT 1;

ALTER TABLE `loans`
  CHANGE `id_livre` `book_id` int(11) NOT NULL,
  CHANGE `id_adherent` `member_id` int(11) NOT NULL,
  CHANGE `date_pret` `loan_date` date NOT NULL,
  CHANGE `date_retour` `return_date` date NOT NULL,
  CHANGE `statut_pret` `loan_status` int(1) NOT NULL DEFAULT 1;

ALTER TABLE `users`
  CHANGE `niveau` `role` varchar(10) NOT NULL;

-- The application compares gender with these exact values.
UPDATE `members` SET `gender` = 'male' WHERE `gender` = 'masculin';
UPDATE `members` SET `gender` = 'female' WHERE `gender` = 'feminin';

-- Free-text values found in the sample data. Add your own as needed.
UPDATE `members` SET `status` = 'Student' WHERE TRIM(`status`) = 'Etudiant';
UPDATE `members` SET `profession` = 'IT specialist' WHERE TRIM(`profession`) = 'informaticien';
UPDATE `members` SET `profession` = 'IT' WHERE TRIM(`profession`) = 'informatique';
UPDATE `books` SET `book_condition` = 'New' WHERE TRIM(`book_condition`) = 'Neuf';
UPDATE `books` SET `category` = 'Novel' WHERE TRIM(`category`) = 'Roman';
UPDATE `books` SET `category` = 'Poem' WHERE TRIM(`category`) = 'Poeme';
UPDATE `books` SET `summary` = 'If I knew' WHERE TRIM(`summary`) = 'Si Je savais';
