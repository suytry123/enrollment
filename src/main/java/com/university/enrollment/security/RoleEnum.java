package com.university.enrollment.security;

import static com.university.enrollment.security.PermissionEnum.STUDENT_READ;
import static com.university.enrollment.security.PermissionEnum.STUDENT_WRITE;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.authority.SimpleGrantedAuthority;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum RoleEnum {
	STUDENT(Set.of(STUDENT_READ, STUDENT_WRITE));
	
	private Set<PermissionEnum> permissions;
	
	public Set<SimpleGrantedAuthority> getAuthorities(){
		Set<SimpleGrantedAuthority> grantedAuthorities = this.permissions.stream()
			.map(permission -> new SimpleGrantedAuthority(permission.getDescription()))
			.collect(Collectors.toSet());
			
		SimpleGrantedAuthority roles = new SimpleGrantedAuthority("ROLE_" + this.name());
		grantedAuthorities.add(roles);
		return grantedAuthorities;
	}
}
