package sectiona;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SeriesTest {

    private Series series;

    @BeforeEach
    void setUp() {
        series = new Series();

        // adding one sample series to test with
        SeriesModel s1 = new SeriesModel("101", "Stranger Things", "16", "8");
        series.addSeries(s1);
    }


    @Test
    void TestSearchSeries() {
        SeriesModel found = series.findSeriesById("101");
        assertNotNull(found, "Series should be found");
        assertEquals("Stranger Things", found.SeriesName);
        assertEquals("16", found.SeriesAge);
        assertEquals("8", found.SeriesNumberOfEpisodes);
    }


    @Test
    void TestSearchSeries_SeriesNotFound() {
        SeriesModel found = series.findSeriesById("999");
        assertNull(found, "No series should be found for non-existent id");
    }


    @Test
    void TestUpdateSeries() {
        boolean updated = series.updateSeriesById("101", "New Name", "15", "10");
        assertTrue(updated, "Update should return true for existing series and valid data");

        SeriesModel s = series.findSeriesById("101");
        assertNotNull(s);
        assertEquals("New Name", s.SeriesName);
        assertEquals("15", s.SeriesAge);
        assertEquals("10", s.SeriesNumberOfEpisodes);
    }


    @Test
    void TestDeleteSeries() {
        boolean deleted = series.deleteSeriesById("101");
        assertTrue(deleted, "Delete should succeed for existing series");
        assertNull(series.findSeriesById("101"), "Series should no longer exist after deletion");
    }


    @Test
    void TestDeleteSeries_SeriesNotFound() {
        boolean deleted = series.deleteSeriesById("999");
        assertFalse(deleted, "Delete should return false for non-existent id");
    }


    @Test
    void TestSeriesAgeRestriction_AgeValid() {
        assertTrue(series.isValidAge("2"));
        assertTrue(series.isValidAge("10"));
        assertTrue(series.isValidAge("18"));
    }


    @Test
    void TestSeriesAgeRestriction_SeriesAgeInValid() {
        assertFalse(series.isValidAge("1"));
        assertFalse(series.isValidAge("19"));
        assertFalse(series.isValidAge("abc"));
        assertFalse(series.isValidAge(null));
    }
}

