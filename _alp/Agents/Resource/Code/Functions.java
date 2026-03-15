double logNextRouteStep()
{/*ALCODESTART::1773532117374*/
if (route == null) {
    traceln(getName() + " has no route");
    return;
}

currentRouteIndex++;

if (currentRouteIndex >= route.pathNodeNames.size()) {
    traceln(getName() + " reached final route node");
    return;
}

String nodeName = route.pathNodeNames.get(currentRouteIndex);
String action = route.nodeActions.get(currentRouteIndex);

traceln(getName() + " reached " + nodeName + " => " + action);
/*ALCODEEND*/}

