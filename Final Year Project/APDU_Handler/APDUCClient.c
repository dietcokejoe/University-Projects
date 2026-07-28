#include <stdlib.h>
#include <string.h>
#include <stdio.h>
#include <errno.h>
#include <sys/types.h>
#include <sys/socket.h>
#include <netinet/in.h>
#include <netinet/tcp.h>
#include <unistd.h>
#include <sys/time.h>
#include <arpa/inet.h>
void errorp(char* msg)
{
    perror(msg);
    exit(1);
}

int main (void){
    //This is a test client for command specific tests
    struct sockaddr_in serv_addr;
    int portnum = 5100;
    int clientfd;

    printf("started\n");
    if ((clientfd = socket(AF_INET, SOCK_STREAM, 0)) < 0) {

        printf("Error while creating the socket\n");

        exit(1);

    }
    serv_addr.sin_family = AF_INET;
    serv_addr.sin_port = htons(portnum);
    inet_pton(AF_INET, "127.0.0.1", &serv_addr.sin_addr);
    printf("Socket created\n");

    //connect
    if ((connect(clientfd, (struct sockaddr*) &serv_addr, sizeof(serv_addr))) < 0){
        printf("connect failed\n");
        exit(1);
    }
    printf("connected\n");

    uint8_t apdu[] = { 0x80, 0xC2, 0x00, 0x00, 0x09, 0xD3, 0x07, 0x82, 0x02, 0x01, 0x81, 0x90, 0x01, 0x03};//Menu selection
    //uint8_t apdu[] = {0x80, 0xF2, 0x01, 0x0C, 0x00};\\Status

    uint8_t byteArray[1024] = { 0 };
    
    uint8_t header[2];
    uint16_t len = sizeof(apdu);
    printf("%u\n", (unsigned int)len);
    header[0] = (len >> 8) & 0xFF;
    header[1] = len & 0xFF;
    if ((write(clientfd, header , sizeof(header))) < 0){
	    printf("Write failed\n");
	    exit(1);
    }
    if ((write(clientfd, apdu , sizeof(apdu))) < 0){
	printf("Write failed\n");
	exit(1);
    }
    printf("Send\n");
    ssize_t n = read(clientfd, byteArray, sizeof(byteArray));
    if (n > 0){
	    printf("recieved %zd byted:\n", n);
	    for (ssize_t i = 0; i < n; i++)
	        printf("%02X ", byteArray[i]);
	    printf("\n");
    }
    close(clientfd);
    return 0;
}
