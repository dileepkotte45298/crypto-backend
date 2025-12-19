package com.protech.webserver.service.communications;

import com.protech.datamodel.common.CommunicationMode;
import com.protech.datamodel.user.Signal;
import com.protech.datamodel.user.User;

public interface AbstractCommunication {

    public void send(Signal signal,User fromuser,User toUser );

    public CommunicationMode getCommunicationMode();

}
