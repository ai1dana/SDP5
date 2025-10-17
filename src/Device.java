public interface Device {
    void operate(); //вкл,выкл
    String getStatus(); //получить статус устр

    void setTimer(int time); //for settinr time
    void setParametr(String parametr, String value); // наприимер яркость для освящ или темп для термостака

    String getDetailedStatus(); // состояние устр щяс
    void getscheduleOperation(String operation, String time); // например вкл муз по расписан

}
