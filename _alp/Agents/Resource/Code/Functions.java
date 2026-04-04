int ConveyorIndex()
{/*ALCODESTART::1773751685199*/
switch (endpoint_index) {
	case 0, 1, 2, 3: return 0;
	case 4, 5, 6, 7: return 1;
	case 8, 9, 10, 11: return 2;
	case 12, 13, 14, 15, 16: return 3;
	case 17, 18, 19, 20, 21: return 4;
	case 22, 23, 24, 25: return 5;
	default: return -1;
	} 
/*ALCODEEND*/}

