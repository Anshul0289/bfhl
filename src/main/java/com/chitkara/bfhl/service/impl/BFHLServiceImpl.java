package com.chitkara.bfhl.service.impl;

import com.chitkara.bfhl.dto.RequestDTO;
import com.chitkara.bfhl.dto.ResponseDTO;
import com.chitkara.bfhl.service.BFHLService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BFHLServiceImpl implements BFHLService {

    @Override
    public ResponseDTO process(RequestDTO request) {

        List<String> odd = new ArrayList<>();
        List<String> even = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> special = new ArrayList<>();

        int sum = 0;
        StringBuilder allLetters = new StringBuilder();

        for (String item : request.getData()) {

            if (item.matches("\\d+")) {

                int num = Integer.parseInt(item);
                sum += num;

                if (num % 2 == 0)
                    even.add(item);
                else
                    odd.add(item);

            }

            else if (item.matches("[a-zA-Z]+")) {

                alphabets.add(item.toUpperCase());
                allLetters.append(item);

            }

            else {

                special.add(item);

            }
        }

        String concat = alternateCaps(
                allLetters.reverse().toString()
        );

        ResponseDTO response = new ResponseDTO();

        response.setIs_success(true);

        // CHANGE THESE
        response.setUser_id("anshul_kumar_17022004");
        response.setEmail("anshul0289.be23@chitkara.edu.in");
        response.setRoll_number("2310990289");

        response.setOdd_numbers(odd);
        response.setEven_numbers(even);
        response.setAlphabets(alphabets);
        response.setSpecial_characters(special);
        response.setSum(String.valueOf(sum));
        response.setConcat_string(concat);

        return response;
    }

    private String alternateCaps(String s) {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            if (i % 2 == 0)
                result.append(Character.toUpperCase(s.charAt(i)));
            else
                result.append(Character.toLowerCase(s.charAt(i)));
        }

        return result.toString();
    }
}