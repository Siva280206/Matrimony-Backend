package com.matrimony.DTO.user;

import com.matrimony.Model.DeletionReason;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDeleteRequest {

    private DeletionReason deletionReason;
    private String deletionComment;
    private String updatedBy;
}
