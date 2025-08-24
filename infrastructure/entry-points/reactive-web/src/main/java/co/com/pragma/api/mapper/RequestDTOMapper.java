package co.com.pragma.api.mapper;

import co.com.pragma.api.dto.RequestDTO;
import co.com.pragma.model.request.Request;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RequestDTOMapper {
    RequestDTO toResponse(Request request);

    List<RequestDTO> toResponseList(List<Request> request);

    Request toModel(RequestDTO applicationDTO);
}
