double createDeliveryTask(int configId,String productType,String fromNodeName,String toNodeName,double releaseTime,double dueTime)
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

double completeTask(TransportTask t)
{/*ALCODESTART::1773455387872*/
activeTasks.remove(t);
t.completed = true;
finishedTasks.add(t);

traceln("Completed task: " + t.configId
    + " from=" + t.fromNodeName
    + " to=" + t.toNodeName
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

