package co.com.pragma.api.mapper;

import co.com.pragma.api.dto.StatusDTO;
import co.com.pragma.model.status.Status;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StatusDTOMapper {
    StatusDTO toResponse(Status status);

    List<StatusDTO> toResponseList(List<Status> listStatus);

    Status toModel(StatusDTO statusDTO);
}
