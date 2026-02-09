package com.track.task.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
import org.springframework.stereotype.Repository;

import com.track.task.domain.entity.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, UUID> {

}
