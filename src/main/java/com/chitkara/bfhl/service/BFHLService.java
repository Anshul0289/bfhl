package com.chitkara.bfhl.service;

import com.chitkara.bfhl.dto.RequestDTO;
import com.chitkara.bfhl.dto.ResponseDTO;

public interface BFHLService {

    ResponseDTO process(RequestDTO request);

}