package ru.speed320.racing_club.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.speed320.racing_club.model.Rating;
import ru.speed320.racing_club.model.RatingId;

@Repository
public interface RatingRepository extends JpaRepository<Rating, RatingId> {
}
