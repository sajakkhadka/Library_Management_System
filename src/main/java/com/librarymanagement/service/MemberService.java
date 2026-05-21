package com.librarymanagement.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.librarymanagement.dto.MemberDto;

public interface MemberService {
	void addMember(MemberDto mm);
	void deleteMemeber(Long id);
	void updateMember(MemberDto mm);
	List<MemberDto> getMemberList();
	MemberDto getMemberById(Long id);
	Page<MemberDto> getMemebrList(Pageable pageable);
	

}
