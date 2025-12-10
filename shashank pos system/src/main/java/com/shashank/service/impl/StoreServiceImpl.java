package com.shashank.service.impl;

import com.shashank.domain.StoreStatus;
import com.shashank.mapper.StoreMapper;
import com.shashank.model.Store;
import com.shashank.model.User;
import com.shashank.payload.dto.StoreDTO;
import com.shashank.repository.StoreRepository;
import com.shashank.service.StoreService;
import com.shashank.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StoreServiceImpl implements StoreService {

    private final StoreRepository storeRepository;
    private final UserService userService;

    @Override
    public StoreDTO createStore(StoreDTO storeDto, User user) {
        Store store = StoreMapper.toEntity(storeDto, user);
        Store savedStore = storeRepository.save(store);
        return StoreMapper.toDTO(savedStore);
    }

    @Override
    public StoreDTO getStoreById(Long id) throws Exception {
        Store store = storeRepository.findById(id).orElseThrow(() -> new Exception("Store not found"));
        return StoreMapper.toDTO(store);
    }

    @Override
    public List<StoreDTO> getAllStores(StoreStatus status) {
        List<Store> list = storeRepository.findAll();
        return list.stream().map(StoreMapper::toDTO).toList();
    }

    @Override
    public Store getStoreByAdmin() {
        User admin = userService.getCurrentUser();
        return storeRepository.findByStoreAdminId(admin.getId());
    }

    @Override
    public StoreDTO getStoreByEmployee() throws Exception {
        User currentUser = userService.getCurrentUser();
        if (currentUser == null) {
            throw new Exception("you don't have access to this resource");
        }
        return StoreMapper.toDTO(currentUser.getStore());
    }

    @Override
    public StoreDTO updateStore(Long id, StoreDTO storeDto) {
        return null;
    }

    @Override
    public StoreDTO deleteStore() {
        return null;
    }
}
//stor api - 30.35