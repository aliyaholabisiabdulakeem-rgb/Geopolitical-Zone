import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class GeoPoliticalZoneTest {
    @Test
    public void testThatAppCanIdentifyStates(){
        assertEquals("Enugu is in South East", GeoPoliticalZone.SOUTH_EAST.getResult("Enugu"));
        assertEquals("Kano is in North West", GeoPoliticalZone.NORTH_WEST.getResult("Kano"));
        assertEquals("Oyo is in South West", GeoPoliticalZone.SOUTH_WEST.getResult("Oyo"));
    }

    @Test
    public void testThatLagosIsInTheSouthWest() {
        assertEquals("Lagos is in South West", GeoPoliticalZone.SOUTH_WEST.getResult("Lagos"));
    }

    @Test
    public void testThatRiversIsInTheSouthSouth() {
        assertEquals("Rivers is in South South", GeoPoliticalZone.SOUTH_SOUTH.getResult("Rivers"));
    }

    @Test
    public void testThatStatesCanBeEnteredInLowerCase() {
        assertEquals(true, GeoPoliticalZone.SOUTH_WEST.contains("lagos"));
        assertEquals("lagos is in South West", GeoPoliticalZone.SOUTH_WEST.getResult("lagos"));
    }

    @Test
    public void testThatStatesCanBeEnteredInUpperCase() {
        assertEquals(true, GeoPoliticalZone.NORTH_WEST.contains("KANO"));
        assertEquals("KANO is in North West", GeoPoliticalZone.NORTH_WEST.getResult("KANO"));
    }

    @Test
    public void testThatStatesCanBeEnteredWithMixedCase() {
        assertEquals(true, GeoPoliticalZone.SOUTH_EAST.contains("EnUgU"));
    }

    @Test
    public void testThatWhenLondonIsInputed_ItReturnsInvalid() {
        assertEquals("", GeoPoliticalZone.SOUTH_WEST.getResult("London"));
        assertEquals(false, GeoPoliticalZone.SOUTH_WEST.contains("London"));
    }

    @Test
    public void testThatAppCAnnotCollectEmptyString_ItReturnsInvalid() {
        assertEquals(false, GeoPoliticalZone.SOUTH_WEST.contains(""));
        assertEquals("", GeoPoliticalZone.SOUTH_WEST.getResult(""));
    }

    @Test
    public void testThatStstesCanBeInputtedWithSpacesBetweenThem_egAkwaIbom() {
        assertEquals(true, GeoPoliticalZone.SOUTH_SOUTH.contains("Akwa Ibom"));
        assertEquals("Akwa Ibom is in South South", GeoPoliticalZone.SOUTH_SOUTH.getResult("Akwa Ibom"));
    }
}
