double createDeliveryTask(String configId,String productType,String fromNodeName,String toNodeName,double releaseTime,double dueTime)
{/*ALCODESTART::1773451095500*/
TransportTask t = new TransportTask();

t.configId = configId;
t.productType = productType;
t.fromNodeName = fromNodeName;
t.toNodeName = toNodeName;
t.releaseTime = releaseTime;
t.dueTime = dueTime;
t.taskType = "DELIVERY";
t.assigned = false;
t.completed = false;

t.route = getRoute(t.fromNodeName, t.toNodeName);

if (t.route != null) {
    t.routeId = t.route.routeId;
    traceln("TASK " + t + " linked to route " + t.routeId);
} else {
    traceln("WARNING: no route found for task from " + t.fromNodeName + " to " + t.toNodeName);
}

pendingTasks.add(t);
/*ALCODEEND*/}

TransportTask getNextReleasedTask()
{/*ALCODESTART::1773453747671*/
TransportTask best = null;

for (TransportTask t : pendingTasks) {
    if (!t.assigned && t.releaseTime <= time()) {
        if (best == null || t.dueTime < best.dueTime) {
            best = t;
        }
    }
}

if (best != null) {
    best.assigned = true;
    pendingTasks.remove(best);
    activeTasks.add(best);
}

return best;
/*ALCODEEND*/}

Node getNodeByName(String name)
{/*ALCODESTART::1773453974511*/
                      
    if (name.equals("seizing2")) return seizing2;
    if (name.equals("seizing3")) return seizing3;
    if (name.equals("seizing4")) return seizing4;
    if (name.equals("seizing5")) return seizing5;
    if (name.equals("seizing6")) return seizing6;
    if (name.equals("parking1")) return parking1;
    if (name.equals("assemblystation1_endpoint1")) return assemblystation1_endpoint1;
    if (name.equals("assemblystation1_endpoint2")) return assemblystation1_endpoint2;
    if (name.equals("assemblystation1_endpoint3")) return assemblystation1_endpoint3;
    if (name.equals("assemblystation2_endpoint1")) return assemblystation2_endpoint1;
    if (name.equals("assemblystation2_endpoint2")) return assemblystation2_endpoint2;
    if (name.equals("assemblystation2_endpoint3")) return assemblystation2_endpoint3;
    if (name.equals("assemblystation4_endpoint1")) return assemblystation4_endpoint1;
    if (name.equals("assemblystation4_endpoint2")) return assemblystation4_endpoint2;
    if (name.equals("assemblystation4_endpoint3")) return assemblystation4_endpoint3;
    if (name.equals("assemblystation4_endpoint4")) return assemblystation4_endpoint4;
    if (name.equals("assemblystation5_endpoint1")) return assemblystation5_endpoint1;
    if (name.equals("assemblystation5_endpoint2")) return assemblystation5_endpoint2;
    if (name.equals("assemblystation5_endpoint3")) return assemblystation5_endpoint3;
    if (name.equals("assemblystation6_endpoint1")) return assemblystation6_endpoint1;
    if (name.equals("assemblystation6_endpoint2")) return assemblystation6_endpoint2;
    if (name.equals("assemblystation6_endpoint3")) return assemblystation6_endpoint3;

    if (name.equals("subassemble1_endpoint1")) return subassemble1_endpoint1;
    if (name.equals("subassemble1_endpoint2")) return subassemble1_endpoint2;
    if (name.equals("subassemble1_endpoint3")) return subassemble1_endpoint3;
    if (name.equals("subassemble1_endpoint4")) return subassemble1_endpoint4;
    if (name.equals("subassemble2_endpoint1")) return subassemble2_endpoint1;
    if (name.equals("subassemble2_endpoint2")) return subassemble2_endpoint2;
    if (name.equals("subassemble2_endpoint3")) return subassemble2_endpoint3;
    if (name.equals("subassemble2_endpoint4")) return subassemble2_endpoint4;
    if (name.equals("subassemble3_endpoint1")) return subassemble3_endpoint1;
    if (name.equals("subassemble3_endpoint2")) return subassemble3_endpoint2;
    if (name.equals("subassemble3_endpoint3")) return subassemble3_endpoint3;
    if (name.equals("subassemble3_endpoint4")) return subassemble3_endpoint4;
    if (name.equals("subassemble4_endpoint1")) return subassemble4_endpoint1;
    if (name.equals("subassemble4_endpoint2")) return subassemble4_endpoint2;
    if (name.equals("subassemble4_endpoint3")) return subassemble4_endpoint3;
    if (name.equals("subassemble4_endpoint4")) return subassemble4_endpoint4;
    if (name.equals("subassemble4_endpoint5")) return subassemble4_endpoint5;
    if (name.equals("subassemble5_endpoint1")) return subassemble5_endpoint1;
    if (name.equals("subassemble5_endpoint2")) return subassemble5_endpoint2;
    if (name.equals("subassemble5_endpoint3")) return subassemble5_endpoint3;
    if (name.equals("subassemble5_endpoint4")) return subassemble5_endpoint4;
    if (name.equals("subassemble5_endpoint5")) return subassemble5_endpoint5;
    if (name.equals("subassemble6_endpoint1")) return subassemble6_endpoint1;
    if (name.equals("subassemble6_endpoint2")) return subassemble6_endpoint2;
    if (name.equals("subassemble6_endpoint3")) return subassemble6_endpoint3;
    if (name.equals("subassemble6_endpoint4")) return subassemble6_endpoint4;

    traceln("Unknown node name: " + name);
    return null;

/*ALCODEEND*/}

double completeTask(TransportTask task)
{/*ALCODESTART::1773455387872*/
 activeTasks.remove(task);
    task.completed = true;
    finishedTasks.add(task);

    if ("PICKUP_EMPTY_MODULE".equals(task.taskType)) {

        task.module.state = "LOADED";
        task.module.currentNodeName = task.toNodeName;

        TransportTask deliveryTask = new TransportTask();

        deliveryTask.configId = task.configId;
        deliveryTask.productType = task.productType;
        deliveryTask.fromNodeName = task.finalSourceNodeName;
        deliveryTask.toNodeName = task.finalDestinationNodeName;
        deliveryTask.releaseTime = time();
        deliveryTask.dueTime = task.dueTime;
        deliveryTask.taskType = "DELIVERY_LOADED_MODULE";
        deliveryTask.assigned = false;
        deliveryTask.completed = false;

        deliveryTask.module = task.module;
        deliveryTask.moduleId = task.moduleId;
        deliveryTask.parkingNodeName = task.parkingNodeName;
        deliveryTask.parentOrderId = task.parentOrderId;

        RouteDefinition r = getRoute(deliveryTask.fromNodeName, deliveryTask.toNodeName);
        if (r != null) {
            deliveryTask.route = r;
            deliveryTask.routeId = r.routeId;
        } else {
            traceln("WARNING: no route found for delivery task from "
                + deliveryTask.fromNodeName + " to " + deliveryTask.toNodeName);
        }

        pendingTasks.add(deliveryTask);

        traceln("TASK CREATED: " + deliveryTask.taskType
            + " from=" + deliveryTask.fromNodeName
            + " to=" + deliveryTask.toNodeName
            + " module=" + deliveryTask.moduleId);
    }
    else if ("DELIVERY_LOADED_MODULE".equals(task.taskType)) {

        task.module.state = "AT_STATION";
        task.module.currentNodeName = task.toNodeName;

        TransportTask returnTask = new TransportTask();

        returnTask.configId = task.configId + "_RETURN";
        returnTask.productType = task.productType;
        returnTask.fromNodeName = task.toNodeName;
        returnTask.toNodeName = task.parkingNodeName;
        returnTask.releaseTime = time();
        returnTask.dueTime = task.dueTime;
        returnTask.taskType = "RETURN_EMPTY_MODULE";
        returnTask.assigned = false;
        returnTask.completed = false;

        returnTask.module = task.module;
        returnTask.moduleId = task.moduleId;
        returnTask.parkingNodeName = task.parkingNodeName;
        returnTask.parentOrderId = task.parentOrderId;

        RouteDefinition r = getRoute(returnTask.fromNodeName, returnTask.toNodeName);
        if (r != null) {
            returnTask.route = r;
            returnTask.routeId = r.routeId;
        } else {
            traceln("WARNING: no route found for return task from "
                + returnTask.fromNodeName + " to " + returnTask.toNodeName);
        }

        pendingTasks.add(returnTask);

        traceln("TASK CREATED: " + returnTask.taskType
            + " from=" + returnTask.fromNodeName
            + " to=" + returnTask.toNodeName
            + " module=" + returnTask.moduleId);
    }
    else if ("RETURN_EMPTY_MODULE".equals(task.taskType)) {

        task.module.state = "PARKED";
        task.module.currentNodeName = task.toNodeName;
        task.module.assigned = false;
        task.module.currentOrderId = "";

        traceln("MODULE PARKED: " + task.module.moduleId
            + " at " + task.module.currentNodeName);
    }

    traceln("Completed task: " + task.configId
        + " from=" + task.fromNodeName
        + " to=" + task.toNodeName
        + " at time=" + time());
/*ALCODEEND*/}

double createRoute(String  routeId,String  startNodeName,String  endNodeName,ArrayList<String> pathNodeNames,ArrayList<String> nodeActions)
{/*ALCODESTART::1773530556246*/
RouteDefinition r = new RouteDefinition();

r.routeId = routeId;
r.startNodeName = startNodeName;
r.endNodeName = endNodeName;
r.pathNodeNames = pathNodeNames;
r.nodeActions = nodeActions;

routes.add(r);

traceln("ROUTE CREATED: " + routeId + " from " + startNodeName + " to " + endNodeName);
/*ALCODEEND*/}

RouteDefinition getRoute(String  startNodeName,String  endNodeName)
{/*ALCODESTART::1773530631694*/
for (RouteDefinition r : routes) {
    if (r.startNodeName.equals(startNodeName) && r.endNodeName.equals(endNodeName)) {
        return r;
    }
}
return null;
/*ALCODEEND*/}

CarrierModule createCarrierModule(String parkingNodeName)
{/*ALCODESTART::1773685396116*/
    CarrierModule m = new CarrierModule();

    m.moduleId = "module" + (++moduleCounter);
    m.state = "PARKED";
    m.currentNodeName = parkingNodeName;
    m.homeParkingNodeName = parkingNodeName;
    m.assigned = false;
    m.currentOrderId = "";

    carrierModules.add(m);

    traceln("MODULE CREATED: " + m.moduleId + " parked at " + parkingNodeName);
    return m;
/*ALCODEEND*/}

CarrierModule getFreeModule()
{/*ALCODESTART::1773685716560*/
    for (CarrierModule m : carrierModules) {
        if ("PARKED".equals(m.state) && !m.assigned) {
            return m;
        }
    }
    return null;
/*ALCODEEND*/}

TransportTask createDeliveryCycleTask(String configId,String productType,String sourceNodeName,String destinationNodeName,double releaseTime,double dueTime)
{/*ALCODESTART::1773686265549*/
CarrierModule m = getFreeModule();

    if (m == null) {
        traceln("WARNING: no free module available for order " + configId
            + " from " + sourceNodeName + " to " + destinationNodeName);
        return null;
    }

    m.assigned = true;
    m.state = "RESERVED";
    m.currentOrderId = configId;

    TransportTask pickupTask = new TransportTask();

    pickupTask.configId = configId;
    pickupTask.productType = productType;
    pickupTask.fromNodeName = m.currentNodeName;          // parking
    pickupTask.toNodeName = sourceNodeName;               // pickup/startpoint
    pickupTask.releaseTime = releaseTime;
    pickupTask.dueTime = dueTime;
    pickupTask.taskType = "PICKUP_EMPTY_MODULE";
    pickupTask.assigned = false;
    pickupTask.completed = false;

    pickupTask.module = m;
    pickupTask.moduleId = m.moduleId;
    pickupTask.parkingNodeName = m.homeParkingNodeName;
    pickupTask.finalSourceNodeName = sourceNodeName;
    pickupTask.finalDestinationNodeName = destinationNodeName;
    pickupTask.parentOrderId = configId;

    RouteDefinition r = getRoute(pickupTask.fromNodeName, pickupTask.toNodeName);
    if (r != null) {
        pickupTask.route = r;
        pickupTask.routeId = r.routeId;
    } else {
        traceln("WARNING: no route found for pickup task from "
            + pickupTask.fromNodeName + " to " + pickupTask.toNodeName);
    }

    pendingTasks.add(pickupTask);

    traceln("MODULE RESERVED: " + m.moduleId + " for order " + configId);
    traceln("TASK CREATED: " + pickupTask.taskType
        + " from=" + pickupTask.fromNodeName
        + " to=" + pickupTask.toNodeName
        + " module=" + pickupTask.moduleId);
        
        return pickupTask;
/*ALCODEEND*/}

double initParkingSystem()
{/*ALCODESTART::1773689523345*/
parkingNodeNames.clear();

    parkingNodeNames.add("parking1");
    // later if needed:
    // parkingNodeNames.add("parking2");
    // parkingNodeNames.add("parking3");
    // parkingNodeNames.add("parking4");

    for (int i = 0; i < 80; i++) {
        createCarrierModule("parking1");
    }
/*ALCODEEND*/}

