package co.com.pragma.api.mapper;

import co.com.pragma.api.dto.LoanTypeDTO;
import co.com.pragma.model.loantype.LoanType;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LoanTypeDTOMapper {
    LoanTypeDTO toResponse(LoanType loanType);

    List<LoanTypeDTO> toResponseList(List<LoanType> listLoanType);

    LoanType toModel(LoanTypeDTO loanTypeDTO);
}
