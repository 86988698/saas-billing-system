package com.shashank.service;

import com.shashank.domain.StoreStatus;
import com.shashank.model.Store;
import com.shashank.model.User;
import com.shashank.payload.dto.StoreDTO;

import java.util.List;

public interface StoreService {

    StoreDTO createStore(StoreDTO storeDto, User user);

    StoreDTO getStoreById(Long id) throws Exception;

    List<StoreDTO> getAllStores(StoreStatus status);

    //Store getStoreByAdminId();
    Store getStoreByAdmin();

    StoreDTO getStoreByEmployee() throws Exception;

    StoreDTO updateStore(Long id, StoreDTO storeDto);

    StoreDTO deleteStore();

//    UserDTO addEmployee(Long id, UserDTO userDto);
//
//    List<UserDTO> getEmployeesByStore(Long storeId);
//
//    StoreDTO moderateStore(Long storeId, StoreStatus action);
}
