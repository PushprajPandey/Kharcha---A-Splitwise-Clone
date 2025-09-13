package com.bitforge.splitwise.commands;

import com.bitforge.splitwise.controllers.SettleUpController;
import com.bitforge.splitwise.dtos.SettleUpUserRequestDTO;
import com.bitforge.splitwise.dtos.SettleUpUserResponseDTO;
import com.bitforge.splitwise.exceptions.InvalidCommandException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SettleUpGroupCommand implements Command {
    private final SettleUpController settleUpController;

    @Autowired
    public SettleUpGroupCommand(SettleUpController settleUpController) {
        this.settleUpController = settleUpController;
    }

    @Override
public boolean matches(String input) throws InvalidCommandException {
    List<String> words = List.of(input.split(" "));
    return words.get(0).equalsIgnoreCase("SettleUpGroup"); 
}

    @Override
    public void execute(String input) {
        try {
            List<String> words = List.of(input.split(" "));
            Long groupId = Long.valueOf(words.get(1));

            SettleUpUserResponseDTO responseDTO = settleUpController.settleUpUser(
                SettleUpUserRequestDTO.builder().userId(groupId).build()
            );
            
            if (responseDTO != null) {
                System.out.println("Settlement completed for group " + groupId);
            } else {
                System.out.println("No settlements needed for group " + groupId);
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Invalid group ID format. Please provide a valid number.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Usage: SettleUpGroup <groupId>");
        } catch (Exception e) {
            System.out.println("An error occurred during group settlement: " + e.getMessage());
        }
    }
}