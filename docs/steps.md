============================================
Step 2
added taskDispatcher cyclic event to trigger task execution
added taskToInject to pass selected tasks into Source
added getNextReleasedTask() to move ready tasks from pendingTasks to activeTasks
changed Source from rate-based creation to inject()-based creation
made Source spawn Resource agents at the task source node
added task fields into Resource and initialized them on injection
added getNodeByName() to resolve source/destination node names
changed moveByTransporter to use task-based destination instead of fixed node
added completeTask() to move finished jobs from activeTasks to finishedTasks
connected moveByTransporter unloading completion to task completion
============================================
step1
created TransportTask as a new agent type
added task fields like config, product type, source, destination, release time, and due time
added pendingTasks, activeTasks, and finishedTasks collections in Main
added createDeliveryTask() to create delivery jobs
added startup logic to generate sample tasks at simulation start
added debug text to show task creation in the model
==================================================
AlreadyExists:
Source → MoveByTransporter → Convey → Sink

1.Source

    Creates Resource agents (process-modeling entities).
    Rate: 1 per second.
    Max arrivals: 1.
    Initial location: node seizing2.

2.  MoveByTransporter
    An AGV from transporterFleet is seized, loads the resource, moves it to a single fixed destination: subassemble1_endpoint1 (likely meant to be subAssembly1_endpoint1).
    Dispatching: shortest path.
    After delivery: release transporter, AGV returns to nearest home (home nodes: seizing2, seizing3, seizing4, seizing5, seizing6).

3.Convey
Resource is moved on conveyor subconveyor1 (source and target both on subconveyor1; entity is removed from conveyor when done).

4.Sink
Entity is destroyed (workflow end).
So the workflow is: create one Resource → AGV carries it to one subassembly endpoint → conveyor → sink. No dynamic task allocation or multiple destinations in the flowchart.
