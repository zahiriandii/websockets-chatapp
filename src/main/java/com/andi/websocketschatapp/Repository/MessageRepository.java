package com.andi.websocketschatapp.Repository;

import com.andi.websocketschatapp.Model.Message;
import com.andi.websocketschatapp.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import org.springframework.data.domain.Pageable;
import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message,Long>
{
    User findBySenderId(Long senderId);

    @Query("select m from Message m join fetch m.sender where m.roomName.roomName = :roomName order by m.createdAt desc")
    List<Message> findRecentByRoom(@Param("roomName") String roomName, Pageable pageable);
}
