1. Запустить Docker Desktop под администратором
2. Запустить IDE под администратором
3. minikube status
4. #  minikube start <- Выполнить команду, если в выводе предыдущей команды статус Stopped
5. kubectl create namespace mantogin-hw9
6. mvn clean install -U <- собрать приложение
7. docker build --platform linux/amd64 -t mantogin/hw9-order-app:1.0.0 . <- сборка для заливки на dockerhub
8. docker image push mantogin/hw9-order-app:1.0.0 <- размещение образа на dockerhub
9. https://hub.docker.com/repository/docker/mantogin/hw9-order-app/general <- Проверить, что докер залился на докерхаб
10. # kubectl delete -f ./kuber/deployment.yaml <- Удалить развертывание образа
11. # minikube image rm mantogin/hw9-order-app:1.0.0 <- Выполнить команду если в выводе предыдущей комадны в списке образов был образ minikube image rm mantogin/hw9-order-app:1.0.0
12. kubectl apply -f .\kuber\ -n mantogin-hw9
13. minikube tunnel <- Запустить в отдельном окне
14. newman run hw9-postman-collection.json
