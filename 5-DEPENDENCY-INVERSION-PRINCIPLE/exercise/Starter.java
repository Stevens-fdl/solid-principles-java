// DIP Practice Exercise — starter code. OrderProcessor constructs its own
// MySQLDatabase, so swapping storage (or testing without a real DB) means
// editing OrderProcessor itself. See README.md in this folder for the full
// task and requirements.

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

interface OrderRepository {
    void save(String order);
}


class MySQLOrderRepository implements OrderRepository {
    public void save(String order) {
        System.out.println("Saving order to MySQL: " + order);
    }
}

class MongoOrderRepository implements OrderRepository {
    public void save(String order) {
        System.out.println("Saving order to MongoDb: " + order);
    }
}

class InMemoryOrderRepository implements OrderRepository {
    private final List<String> saved = Collections.synchronizedList(new ArrayList<>());

    @Override
    public void save(String order) {
        saved.add(order);
    }

    public List<String> getSavedOrders() {
        return saved;
    }
}

class OrderProcessor {
    private final OrderRepository database;

    public OrderProcessor(OrderRepository database){
        this.database = database;
    }

    public void process(String order) {
        System.out.println("Processing order: " + order);
        database.save(order);
    }
}

public class Starter {
    public static void main(String[] args) {
        // 1. Test double: in-memory fake, read back saved orders
        InMemoryOrderRepository memRepo = new InMemoryOrderRepository();
        OrderProcessor inMemoryProcessor = new OrderProcessor(memRepo);
        inMemoryProcessor.process("order-A");
        System.out.println("Orders saved in memory: " + memRepo.getSavedOrders());

        // 2. Production-ish: MySQL — same OrderProcessor class, zero edits
        OrderProcessor mysqlProcessor = new OrderProcessor(new MySQLOrderRepository());
        mysqlProcessor.process("order-B");

        // 3. (Optional) Mongo — proves a third backend needs no OrderProcessor change
        OrderProcessor mongoProcessor = new OrderProcessor(new MongoOrderRepository());
        mongoProcessor.process("order-C");
    }
}
