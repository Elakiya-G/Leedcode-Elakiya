// Last updated: 12/24/2026, 9:50:12 AM
/**
 * @return {Generator<number>}
 */
var fibGenerator = function* () {
    let a = 0;
    let b = 1;

    while (true) {
        yield a;
        let temp = a + b;
        a = b;
        b = temp;
    }
};