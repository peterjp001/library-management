-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jul 22, 2022 at 04:52 PM
-- Server version: 10.4.24-MariaDB
-- PHP Version: 7.4.29

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `biblio`
--

-- --------------------------------------------------------

--
-- Table structure for table `members`
--

CREATE TABLE `members` (
  `id` int(11) NOT NULL,
  `last_name` varchar(100) NOT NULL,
  `first_name` varchar(100) NOT NULL,
  `national_id` varchar(30) NOT NULL,
  `gender` varchar(20) NOT NULL,
  `birth_date` varchar(20) NOT NULL,
  `address` varchar(200) NOT NULL,
  `phone` varchar(100) NOT NULL,
  `email` varchar(30) NOT NULL,
  `profession` varchar(30) NOT NULL,
  `status` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- Dumping data for table `members`
--

INSERT INTO `members` (`id`, `last_name`, `first_name`, `national_id`, `gender`, `birth_date`, `address`, `phone`, `email`, `profession`, `status`) VALUES
(1, 'Carter', 'Emily', 'SAMPLE-0001', 'female', '2001-03-14', '12 Maple Street', '555-0101', 'emily.carter@example.com', 'Biology student', 'Student'),
(2, 'Bennett', 'Marcus', 'SAMPLE-0002', 'male', '1999-11-02', '48 Oak Avenue', '555-0102', 'marcus.bennett@example.com', 'Law student', 'Student'),
(3, 'Moreau', 'Claire', 'SAMPLE-0003', 'female', '1984-06-27', '7 River Road', '555-0103', 'claire.moreau@example.com', 'Lecturer', 'Staff'),
(4, 'Okafor', 'Daniel', 'SAMPLE-0004', 'male', '2002-08-19', '91 Hill Lane', '555-0104', 'daniel.okafor@example.com', 'Computer science student', 'Student'),
(5, 'Silva', 'Ana', 'SAMPLE-0005', 'female', '1990-01-08', '23 Garden Court', '555-0105', 'ana.silva@example.com', 'Research assistant', 'Staff'),
(6, 'Novak', 'Peter', 'SAMPLE-0006', 'male', '1975-09-30', '5 Station Square', '555-0106', 'peter.novak@example.com', 'Accountant', 'External');

-- --------------------------------------------------------

--
-- Table structure for table `books`
--

CREATE TABLE `books` (
  `id` int(11) NOT NULL,
  `title` varchar(30) NOT NULL,
  `author` varchar(200) NOT NULL,
  `publication_date` varchar(30) NOT NULL,
  `summary` text NOT NULL,
  `category` varchar(20) NOT NULL,
  `quantity` int(11) NOT NULL,
  `book_condition` varchar(10) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- Dumping data for table `books`
--

INSERT INTO `books` (`id`, `title`, `author`, `publication_date`, `summary`, `category`, `quantity`, `book_condition`) VALUES
(1, 'Pride and Prejudice', 'Jane Austen', '1813-01-28', 'Elizabeth Bennet and the proud Mr Darcy misjudge each other before learning to see past first impressions.', 'Novel', 24, 'Good'),
(2, 'Frankenstein', 'Mary Shelley', '1818-01-01', 'A young scientist creates a living being, then abandons it, with tragic consequences for both.', 'Novel', 15, 'Good'),
(3, 'A Christmas Carol', 'Charles Dickens', '1843-12-19', 'Three spirits show the miser Ebenezer Scrooge his past, present and possible future.', 'Novel', 12, 'New'),
(4, 'Moby-Dick', 'Herman Melville', '1851-10-18', 'Captain Ahab leads his crew on an obsessive hunt for the white whale that maimed him.', 'Novel', 6, 'Worn'),
(5, 'Leaves of Grass', 'Walt Whitman', '1855-07-04', 'A landmark collection of free-verse poems celebrating nature, the body and everyday life.', 'Poetry', 11, 'Good'),
(6, 'On the Origin of Species', 'Charles Darwin', '1859-11-24', 'Darwin sets out the evidence for evolution by natural selection.', 'Science', 14, 'New'),
(7, 'The Great Gatsby', 'F. Scott Fitzgerald', '1925-04-10', 'Nick Carraway watches his wealthy neighbour Jay Gatsby try to win back a lost love.', 'Novel', 18, 'New'),
(8, 'The Hobbit', 'J. R. R. Tolkien', '1937-09-21', 'Bilbo Baggins leaves his quiet home to help a band of dwarves reclaim their treasure from a dragon.', 'Fantasy', 0, 'Good'),
(9, 'Animal Farm', 'George Orwell', '1945-08-17', 'Farm animals overthrow their owner, only to see their revolution betrayed by its leaders.', 'Novel', 20, 'New'),
(10, 'Nineteen Eighty-Four', 'George Orwell', '1949-06-08', 'Winston Smith rebels against a state that watches everyone and rewrites the truth.', 'Novel', 16, 'Good'),
(11, 'Things Fall Apart', 'Chinua Achebe', '1958-06-17', 'The life of Okonkwo, an Igbo leader, is overturned by the arrival of colonial rule.', 'Novel', 10, 'New'),
(12, 'Silent Spring', 'Rachel Carson', '1962-09-27', 'An account of the harm caused by pesticides that helped start the environmental movement.', 'Science', 0, 'Worn');

-- --------------------------------------------------------

--
-- Table structure for table `reservations`
--

CREATE TABLE `reservations` (
  `id` int(11) NOT NULL,
  `book_id` int(11) NOT NULL,
  `member_id` int(11) NOT NULL,
  `status` tinyint(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- Dumping data for table `reservations`
--

INSERT INTO `reservations` (`id`, `book_id`, `member_id`, `status`) VALUES
(1, 8, 4, 1),
(2, 12, 1, 1);

-- --------------------------------------------------------

--
-- Table structure for table `loans`
--

CREATE TABLE `loans` (
  `id` int(11) NOT NULL,
  `book_id` int(11) NOT NULL,
  `member_id` int(11) NOT NULL,
  `loan_date` date NOT NULL,
  `return_date` date NOT NULL,
  `loan_status` int(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- Dumping data for table `loans`
-- Dates are relative to the import day, so the sample always shows current and overdue loans.
--

INSERT INTO `loans` (`id`, `book_id`, `member_id`, `loan_date`, `return_date`, `loan_status`) VALUES
(1, 10, 1, CURDATE() - INTERVAL 40 DAY, CURDATE() - INTERVAL 28 DAY, 0),
(2, 1, 3, CURDATE() - INTERVAL 30 DAY, CURDATE() - INTERVAL 20 DAY, 0),
(3, 10, 2, CURDATE() - INTERVAL 17 DAY, CURDATE() - INTERVAL 3 DAY, 1),
(4, 9, 4, CURDATE() - INTERVAL 5 DAY, CURDATE() + INTERVAL 7 DAY, 1),
(5, 6, 5, CURDATE() - INTERVAL 2 DAY, CURDATE() + INTERVAL 12 DAY, 1),
(6, 7, 6, CURDATE() - INTERVAL 1 DAY, CURDATE() + INTERVAL 4 DAY, 1);

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `username` varchar(30) NOT NULL,
  `password` text NOT NULL,
  `role` varchar(10) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `username`, `password`, `role`) VALUES
(1, 'admin', 'admin', 'admin');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `members`
--
ALTER TABLE `members`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `books`
--
ALTER TABLE `books`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `reservations`
--
ALTER TABLE `reservations`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `loans`
--
ALTER TABLE `loans`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `members`
--
ALTER TABLE `members`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `books`
--
ALTER TABLE `books`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=13;

--
-- AUTO_INCREMENT for table `reservations`
--
ALTER TABLE `reservations`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `loans`
--
ALTER TABLE `loans`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=27;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
