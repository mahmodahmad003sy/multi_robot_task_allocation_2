void initTasks()
{/*ALCODESTART::1773451278476*/
initParkingSystem();

createDeliveryCycleTask("cfg1", "A", "seizing2", "assemblystation1_endpoint1", 0, 120*minute());
createDeliveryCycleTask("cfg2", "B", "seizing3", "subassemble2_endpoint3", 10*second(), 130*minute());
createDeliveryCycleTask("cfg3", "C", "seizing4", "assemblystation1_endpoint2", 20*second(), 140*minute());
/*ALCODEEND*/}

void taskDispatcher()
{/*ALCODESTART::1773453904418*/
taskToInject = getNextReleasedTask();

if (taskToInject != null) {
    source.inject();
}
/*ALCODEEND*/}

