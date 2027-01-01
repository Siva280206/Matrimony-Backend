package com.matrimony.DTO.user;

import com.matrimony.Model.Enum.DeletionReason;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDeleteRequest {
    private Long id;
    private DeletionReason deletionReason;
    private String deletionComment;
    private String updatedBy;
}
