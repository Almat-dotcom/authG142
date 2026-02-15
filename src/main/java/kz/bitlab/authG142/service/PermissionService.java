package kz.bitlab.authG142.service;

import kz.bitlab.authG142.model.Permission;

import java.util.List;

public interface PermissionService {
    List<Permission> getAll();
    Permission getById(Long id);
}
