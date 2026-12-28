package com.matrimony.Service;

import com.matrimony.Model.ConnectionRequest;

public interface ConnectionRequestService {
    ConnectionRequest sendRequest(Long receiverId);
    ConnectionRequest acceptRequest(Long senderId);
    ConnectionRequest rejectRequest(Long senderId);
}
