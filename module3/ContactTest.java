import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
 
public class ContactTest { 
 
  private Contact c;

  @BeforeEach
  void setUp() {
    c = new Contact("lily", "+1 777 777 7777");
  } 

  @Test 
  void constructor_setsNameCorrectly() { 
    assertEquals("lily", c.getName()); 
  } 
 
  @Test
  void constructor_setsPhoneCorrectly() { 
    assertEquals("+1 777 777 7777", c.getPhone()); 
  } 
 
  @Test
  void getName_returnsExactString_notTransformed() {  
    assertEquals("lily", c.getName());
  } 
 
  @Test
  void toString_containsName() { 
    assertTrue(c.toString().contains("lily"));
  } 
 
  @Test
  void toString_containsPhone() {
    assertTrue(c.toString().contains("+1 777 777 7777"));
  }

  //Lily's test:
  @Test
  void toString_FalsewhenPullingWrongName() {
    assertFalse(c.toString().contains("hazel"));
  }

  @Test
  void toString_WrongPhoneNumber() {
    assertNotEquals("+1 999 999 9999", c.getPhone());
  }

} 