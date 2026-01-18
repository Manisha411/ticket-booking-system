package com.manisha.ticket.inventory_service.repo;

import com.manisha.ticket.inventory_service.domain.Show;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShowRepository extends JpaRepository<Show, Long> {
}
