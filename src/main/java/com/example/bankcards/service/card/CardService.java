package com.example.bankcards.service.card;

import com.example.bankcards.entity.Card; import com.example.bankcards.entity.User;
import com.example.bankcards.exception.ResourceNotFoundException;
import com.example.bankcards.repository.CardRepository; import com.example.bankcards.repository.UserRepository;
import lombok.RequiredArgsConstructor; import org.springframework.data.domain.Page; import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication; import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.Optional;

@Service @RequiredArgsConstructor
public class CardService {
    private final CardRepository cardRepository;
    private final UserRepository userRepository;

    private User getCurrentAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new IllegalStateException("Пользователь не прошел проверку подлинности");
        }
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        return userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("Аутентифицированный пользователь не найден в базе данных"));
    }

    public Page<Card> getCardsForCurrentUser(Pageable pageable) {
        User currentUser = getCurrentAuthenticatedUser();
        return cardRepository.findByOwner(currentUser, pageable);
    }

    public BigDecimal getCardBalance(Long cardId) {
        User currentUser = getCurrentAuthenticatedUser();
        Optional<Card> cardOptional = cardRepository.findByIdAndOwner(cardId, currentUser);
        return cardOptional.map(Card::getBalance)
                .orElseThrow(() -> new ResourceNotFoundException("Карта не найдена или не принадлежит текущему пользователю"));
    }
}

