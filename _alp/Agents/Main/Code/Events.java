void initTasks()
{/*ALCODESTART::1773451278476*/
createDeliveryTask(19, "CYL6", "seizing4", "assemblystation1_endpoint2", 0, 120);
createDeliveryTask(20, "CYL8", "seizing3", "subassemble2_endpoint3", 10, 150);
createDeliveryTask(21, "CYL12", "seizing2", "subassemble6_endpoint3", 20, 180);
/*ALCODEEND*/}

void taskDispatcher()
{/*ALCODESTART::1773453904418*/
taskToInject = getNextReleasedTask();

if (taskToInject != null) {
    source.inject();
}
/*ALCODEEND*/}

