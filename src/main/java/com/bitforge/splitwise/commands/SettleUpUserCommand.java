package com.bitforge.splitwise.commands;

import com.bitforge.splitwise.controllers.SettleUpController;
import com.bitforge.splitwise.dtos.SettleUpUserRequestDTO;
import com.bitforge.splitwise.dtos.SettleUpUserResponseDTO;
import com.bitforge.splitwise.exceptions.InvalidCommandException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SettleUpUserCommand implements Command {
    private final SettleUpController settleUpController;

    @Autowired
    public SettleUpUserCommand(SettleUpController settleUpController) {
        this.settleUpController = settleUpController;
    }

    @Override
public boolean matches(String input) throws InvalidCommandException {
    List<String> words = List.of(input.split(" "));
    return words.get(0).equalsIgnoreCase("SettleUpUser"); 
}

    @Override
    public void execute(String input) {
        try {
            List<String> words = List.of(input.split(" "));
            Long userId = Long.valueOf(words.get(1));

            SettleUpUserResponseDTO responseDTO = settleUpController.settleUpUser(
                SettleUpUserRequestDTO.builder().userId(userId).build()
            );
            
            if (responseDTO != null) {
                System.out.println("Settlement completed successfully for user " + userId);
            } else {
                System.out.println("No settlements needed for user " + userId);
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Invalid user ID format. Please provide a valid number.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Usage: SettleUpUser <userId>");
        } catch (Exception e) {
            System.out.println("An error occurred during settlement: " + e.getMessage());
        }
    }
}