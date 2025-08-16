package repository;

import models.Gate;

import java.util.Date;
import java.util.Optional;
import java.util.TreeMap;

public class GateRepository {
    TreeMap<Long, Gate> gateStore = new TreeMap<>();
    Long previousId = 0L;

    public Gate saveGate(Gate gate){
        gate.setId(previousId);
        gate.setCreated_at(new Date());
        gate.setUpdated_at(new Date());
        gateStore.put(previousId, gate);
        previousId ++;
        return gate;
    }

    public Optional<Gate> getGateById(Long gateId){
        // Dbconnection - select * from table_gate where id = "gateId"
        if (gateStore.containsKey(gateId)){
            return Optional.of(gateStore.get(gateId));
        }
        return Optional.empty();
    }
}

//Hashmap - fetchById - O(1)
//TreeMap - sortedByKey
