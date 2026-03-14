double createDeliveryTask(int configId,String productType,String fromNodeName,String toNodeName,double releaseTime,double dueTime)
{/*ALCODESTART::1773451095500*/
TransportTask t = add_TransportTask();

t.configId = configId;
t.productType = productType;
t.fromNodeName = fromNodeName;
t.toNodeName = toNodeName;
t.releaseTime = releaseTime;
t.dueTime = dueTime;
t.taskType = "DELIVERY";
t.assigned = false;
t.completed = false;

pendingTasks.add(t);
/*ALCODEEND*/}

