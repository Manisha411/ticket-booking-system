package com.manisha.ticket.inventory_service.repo;

import com.manisha.ticket.inventory_service.domain.Seat;
import com.manisha.ticket.inventory_service.domain.SeatStatus;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SeatRepository extends JpaRepository<Seat, Long> {

    @Query("select s from Seat s where s.show.id = :showId and s.status = :status order by s.id asc")
    List<Seat> findSeatsByShowAndStatus(@Param("showId") Long showId,
                                        @Param("status") SeatStatus status,
                                        Pageable pageable);

    List<Seat> findByIdIn(List<Long> ids);

//    List<Seat> findByShowIdOrderByIdAsc(Long showId);

}
