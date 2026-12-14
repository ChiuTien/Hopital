
#Copie des bibliotheques
cp lib/* webapp/WEB-INF/lib/

#Compilation du projet
rm -rf webapp/WEB-INF/classes
mkdir -p webapp/WEB-INF/classes

javac -parameters -cp "lib/*:webapp/WEB-INF/lib/*" -d webapp/WEB-INF/classes $(find src -name "*.java")

#Copie des proprietes de la base de donnee
cp application.properties webapp/WEB-INF/classes

#Deploiement dans Tomcat
jar cf Patient.war -C webapp .

mv Patient.war /opt/Tomcat/webapps/