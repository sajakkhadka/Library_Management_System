package com.librarymanagement.serviceImp;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.librarymanagement.dto.MemberDto;
import com.librarymanagement.model.Member;
import com.librarymanagement.repository.MemberRepository;
import com.librarymanagement.service.MemberService;

@Service
public class MemberServiceImp implements MemberService{
	
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private MemberRepository memberRepo;

	@Override
	public void addMember(MemberDto mm) {
		// TODO Auto-generated method stub
		Member aa=mapper.map(mm, Member.class);
		memberRepo.save(aa);
	}

	@Override
	public void deleteMemeber(Long id) {
		// TODO Auto-generated method stub
		memberRepo.deleteById(id);
		
	}

	@Override
	public void updateMember(MemberDto mm) {
		// TODO Auto-generated method stub
		Member aq=mapper.map(mm, Member.class);
		memberRepo.save(aq);
		
	}

	@Override
	public List<MemberDto> getMemberList() {
		// TODO Auto-generated method stub
		List<Member> m=memberRepo.findAll();
		List<MemberDto> aa=m.stream()
						.map(member->mapper.map(member,MemberDto.class)).
						toList();
		return aa;
	}

	@Override
	public MemberDto getMemberById(Long id) {
		// TODO Auto-generated method stub
		
		Member aa=memberRepo.findById(id).get();
		MemberDto mm=mapper.map(aa, MemberDto.class);
		return mm;
	}

	@Override
	public Page<MemberDto> getMemebrList(Pageable pageable) {
		// TODO Auto-generated method stub
		
		Page<Member> aq=memberRepo.findAll(pageable);
		Page<MemberDto> ae=aq.map(member->mapper.map(member, MemberDto.class));
		return ae;
	}

}
