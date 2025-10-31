Java
@Test
void testHelloBasic() {
// โค้ดจะแดงเถือก เพราะ Greeting ยงัไมม่ ี
    Greeting greeting = new Greeting();
    String result = greeting.sayHello("World");
    assertEquals("Hello, World", result);
}
