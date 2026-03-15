# Step 3 plan

## A — Route system

**We have to:** define real robot routes (not just destination).

**Using:**

- RouteDefinition structure
- list of nodes for the path
- action at each node (straight / turn / load / unload)

**Example route:**

```
route1
start: parking1
nodes: 10 -> 16 -> 20 -> 25
end: assemblystation1_endpoint1
```

**Output:** Robots follow a known path and logs show things like:

- robot1 reached node16 -> turn right
- robot1 reached node20 -> continue straight
- robot1 reached endpoint -> unload

So robots follow routes instead of direct teleport navigation.

### Completed

**What we added:**

- created new agent type: RouteDefinition
- RouteDefinition fields:
  - routeId
  - startNodeName
  - endNodeName
  - pathNodeNames
  - nodeActions

**In Main:**

- added routes population to store all RouteDefinition objects
- added createRoute(...) to create and register a route
- added getRoute(startNodeName, endNodeName) to find matching route

**In TransportTask:**

- added routeId
- added route

**Task logic:**

- when a task is created/released, system calls getRoute(...)
- if match found:
  - task.route is assigned
  - task.routeId is assigned
- if no match found:
  - warning is printed in trace

**In Resource:**

- added route
- added currentRouteIndex = -1
- added function logNextRouteStep()

**In Source → On exit:**

- copied route from taskToInject into agent.route
- initialized agent.currentRouteIndex
- printed route steps for validation

**Startup:**

- added sample routes with createRoute(...)
- route examples were created to match current test task pairs

**What this step gives us:**

- tasks now use predefined routes, not only from/to
- each route has ordered path steps
- each step has an action label like STRAIGHT / TURN_RIGHT / UNLOAD
- route data is transferred from task layer into Resource layer
- trace can show route steps for each injected resource

**Current limitation:**

- route steps are only logged
- AGV does not yet physically move node by node using these route steps
- node names/actions are currently manual metadata for testing and future movement logic

---

## B — Parking system for modules

**We have to:** model where empty modules are stored.

**Using:**

- parking nodes
- module states:
  - parked
  - reserved
  - loaded
  - returned

**Transport cycle becomes:** parking -> pickup -> station -> return parking

**Output:** You see robots:

- robot goes to parking
- robot picks module
- robot delivers to station
- robot returns empty module

Now the simulation matches the real logistics flow.

---

## C — Shift production plan

**We have to:** generate tasks based on production demand.

**Using:** a simple table like:

| time | product | from | to        |
| ---- | ------- | ---- | --------- |
| 0    | A       | sub1 | assembly1 |
| 10   | B       | sub2 | assembly4 |
| 20   | A       | sub3 | assembly2 |

Each row creates a TransportTask.

**Output:** When simulation runs:

- 08:00 task created
- 08:02 robot assigned
- 08:05 delivery finished

Now simulation represents one full production shift.

---

## D — Robot assignment logic

**We have to:** decide which robot performs the task.

**Using:** a function like:

```
selectBestRobot(task)
```

**Rules:**

- robot must be free
- robot closest to pickup
- battery enough

**Output:** Logs like:

- task12 assigned to robot3 (nearest robot)

Robots distribute work automatically.

---

## E — Route conflict control

**We have to:** avoid robots colliding on same path.

**Using:** simple reservation system:

- node.reservedByRobot
- node.reservedUntil

Robot reserves next nodes before moving.

**If blocked:** robot waits

**Output:** Logs like:

- robot2 waiting (node18 reserved by robot1)
- robot1 left node18
- robot2 continues

Now robots share the road safely.

---

# Step 2

- added taskDispatcher cyclic event to trigger task execution
- added taskToInject to pass selected tasks into Source
- added getNextReleasedTask() to move ready tasks from pendingTasks to activeTasks
- changed Source from rate-based creation to inject()-based creation
- made Source spawn Resource agents at the task source node
- added task fields into Resource and initialized them on injection
- added getNodeByName() to resolve source/destination node names
- changed moveByTransporter to use task-based destination instead of fixed node
- added completeTask() to move finished jobs from activeTasks to finishedTasks
- connected moveByTransporter unloading completion toif task completion

---

# Step 1

- created TransportTask as a new agent type
- added task fields like config, product type, source, destination, release time, and due time
- added pendingTasks, activeTasks, and finishedTasks collections in Main
- added createDeliveryTask() to create delivery jobs
- added startup logic to generate sample tasks at simulation start
- added debug text to show task creation in the model

---

# AlreadyExists

Source → MoveByTransporter → Convey → Sink

1. **Source**
   - Creates Resource agents (process-modeling entities).
   - Rate: 1 per second.
   - Max arrivals: 1.
   - Initial location: node seizing2.

2. **MoveByTransporter**
   - An AGV from transporterFleet is seized, loads the resource, moves it to a single fixed destination: subassemble1_endpoint1 (likely meant to be subAssembly1_endpoint1).
   - Dispatching: shortest path.
   - After delivery: release transporter, AGV returns to nearest home (home nodes: seizing2, seizing3, seizing4, seizing5, seizing6).

3. **Convey**
   - Resource is moved on conveyor subconveyor1 (source and target both on subconveyor1; entity is removed from conveyor when done).

4. **Sink**
   - Entity is destroyed (workflow end).

So the workflow is: create one Resource → AGV carries it to one subassembly endpoint → conveyor → sink. No dynamic task allocation or multiple destinations in the flowchart.
