package com.protech.receiver;

import com.protech.datamodel.common.GenericEvent;

public interface DeliveryHandler {
    public void delivery(String topic, GenericEvent payload);
}
