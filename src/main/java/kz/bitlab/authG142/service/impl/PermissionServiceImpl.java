package kz.bitlab.authG142.service.impl;

import kz.bitlab.authG142.model.Permission;
import kz.bitlab.authG142.model.Post;
import kz.bitlab.authG142.repository.PermissionRepository;
import kz.bitlab.authG142.repository.PostRepository;
import kz.bitlab.authG142.service.PermissionService;
import kz.bitlab.authG142.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PermissionServiceImpl implements PermissionService {
    private final PermissionRepository permissionRepository;


    @Override
    public List<Permission> getAll() {
        return permissionRepository.findAll();
    }

    @Override
    public Permission getById(Long id) {
        return permissionRepository.findById(id).get();
    }
}
