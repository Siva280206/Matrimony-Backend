package com.matrimony.Repository;
import com.matrimony.Model.Message;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


public interface MessageRepo extends JpaRepository<Message,Long> {

    List<Message> findByConnectionIdOrderBySentAtAsc(Long connectionId);
}
