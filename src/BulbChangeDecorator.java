public void changeLightBulb(String newBulbType) {
    if (light instanceof BulbChangeDecorator) {
        ((BulbChangeDecorator) light).changeBulb(newBulbType);
    }
}
