package dev.parth.employeemanagement;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.SmartInitializingSingleton;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class PreBootJob implements SmartInitializingSingleton {

    @Override
    public void afterSingletonsInstantiated() {
        log.info("running before app starts");
    }
}